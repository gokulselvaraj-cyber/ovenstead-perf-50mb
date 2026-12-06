export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Alert {
  id: string;
  active: boolean;
  note: string;
  feeAmount?: number;
  ratePercent: number;
  limitAmount: number;
  channel?: string;
  createdAt: string;
  effectiveDate: string;
  region?: string;
  productCode: string;
  score: number;
  dueDate?: string;
  reference: string;
  expiryDate: string;
  updatedAt?: string;
  attempts: number;
  externalId: string;
  term?: number;
  status: string;
  approvedBy: string;
  accountId?: string;
  customerId: string;
  branchCode: string;
  riskBand?: string;
  reasonCode: string;
  priority: number;
  amount?: number;
  currency: string;
}
