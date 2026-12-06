export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface CardAccount {
  id: string;
  attempts: number;
  feeAmount: number;
  dueDate?: string;
  expiryDate: string;
  customerId: string;
  accountId?: string;
  effectiveDate: string;
  updatedAt: string;
  productCode?: string;
  externalId: string;
  term: number;
  reference?: string;
  riskBand: string;
  createdAt: string;
  currency?: string;
  status: string;
  region: string;
  priority?: number;
  ratePercent: number;
  reasonCode: string;
  branchCode?: string;
  score: number;
  active: boolean;
  note?: string;
  limitAmount: number;
  approvedBy: string;
  channel?: string;
  amount: number;
}
