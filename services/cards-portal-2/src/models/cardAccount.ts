export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface CardAccount {
  id: string;
  attempts: number;
  reference: string;
  status?: string;
  reasonCode: string;
  externalId: string;
  effectiveDate?: string;
  dueDate: string;
  score: number;
  riskBand?: string;
  productCode: string;
  ratePercent: number;
  createdAt?: string;
  updatedAt: string;
  active: boolean;
  currency?: string;
  priority: number;
  limitAmount: number;
  accountId?: string;
  term: number;
  channel: string;
  approvedBy?: string;
  region: string;
  note: string;
  branchCode?: string;
  amount: number;
  feeAmount: number;
  expiryDate?: string;
  customerId: string;
}
