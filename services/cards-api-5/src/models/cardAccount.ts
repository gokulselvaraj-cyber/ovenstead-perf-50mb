export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface CardAccount {
  id: string;
  effectiveDate: string;
  reasonCode: string;
  approvedBy?: string;
  priority: number;
  term: number;
  createdAt?: string;
  productCode: string;
  accountId: string;
  dueDate?: string;
  feeAmount: number;
  active: boolean;
  ratePercent?: number;
  reference: string;
  updatedAt: string;
  status?: string;
  note: string;
  customerId: string;
  externalId?: string;
  region: string;
  limitAmount: number;
  riskBand?: string;
  amount: number;
  score: number;
  channel?: string;
  branchCode: string;
  expiryDate: string;
  attempts?: number;
  currency: string;
}
