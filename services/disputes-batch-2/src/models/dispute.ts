export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Dispute {
  id: string;
  region: string;
  channel: string;
  limitAmount?: number;
  amount: number;
  customerId: string;
  expiryDate?: string;
  active: boolean;
  ratePercent: number;
  priority?: number;
  approvedBy: string;
  score: number;
  status?: string;
  reference: string;
  accountId: string;
  branchCode?: string;
  currency: string;
  term: number;
  effectiveDate?: string;
  externalId: string;
  dueDate: string;
  createdAt?: string;
  attempts: number;
  feeAmount: number;
  updatedAt?: string;
  productCode: string;
  reasonCode: string;
  riskBand?: string;
  note: string;
}
