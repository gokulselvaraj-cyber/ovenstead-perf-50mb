export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface ContactAttempt {
  id: string;
  ratePercent: number;
  branchCode: string;
  riskBand?: string;
  status: string;
  customerId: string;
  attempts?: number;
  feeAmount: number;
  externalId: string;
  limitAmount?: number;
  reasonCode: string;
  active: boolean;
  dueDate?: string;
  approvedBy: string;
  region: string;
  currency?: string;
  amount: number;
  channel: string;
  expiryDate?: string;
  priority: number;
  reference: string;
  updatedAt?: string;
  effectiveDate: string;
  score: number;
  createdAt?: string;
  productCode: string;
  note: string;
  term?: number;
  accountId: string;
}
