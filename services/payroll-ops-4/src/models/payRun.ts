export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface PayRun {
  id: string;
  amount: number;
  approvedBy: string;
  limitAmount?: number;
  region: string;
  updatedAt: string;
  note?: string;
  customerId: string;
  riskBand: string;
  term?: number;
  reference: string;
  externalId: string;
  channel?: string;
  currency: string;
  reasonCode: string;
  productCode?: string;
  branchCode: string;
  feeAmount: number;
  status?: string;
  active: boolean;
  ratePercent: number;
  score?: number;
  expiryDate: string;
  dueDate: string;
  attempts?: number;
  createdAt: string;
  effectiveDate: string;
  accountId?: string;
  priority: number;
}
